const $ = id => document.getElementById(id);
const centers = { SKOPJE: [41.9961, 21.4316], OHRID: [41.1125, 20.8016], BITOLA: [41.031, 21.3345] };
const map = L.map('map', { zoomControl: false }).setView(centers.SKOPJE, 15);
const key = encodeURIComponent(document.body.dataset.key);
L.tileLayer(`https://basemaps.cartocdn.com/rastertiles/light_all/{z}/{x}/{y}.png?key=${key}`, {
  maxZoom: 20, attribution: '&copy; OpenStreetMap contributors &copy; CARTO'
}).addTo(map);
const path = L.polyline([], { color: '#1a63d8', weight: 6 }).addTo(map);
let selected, me, timer, request = 0, cityChosen = false;
const layer = L.layerGroup().addTo(map);

function dot(position, color, radius) {
  return L.circleMarker(position, { radius, color: '#fff', weight: 3, fillColor: color, fillOpacity: 1 });
}

function clearRoute() {
  selected = null;
  path.setLatLngs([]);
  $('route').hidden = true;
}

function show(s) {
  clearRoute();
  selected = s;
  $('code').textContent = `Scooter ${s.code}`;
  $('battery').textContent = `Battery ${s.battery}%`;
  $('rent').href = `/rent/${s.id}`;
  $('card').hidden = false;
}

function notify(message) {
  $('status').textContent = message;
  $('status').hidden = !message;
}

async function load() {
  clearTimeout(timer);
  const current = ++request;
  try {
    const response = await fetch(`/api/scooters?city=${$('city').value}`);
    if (!response.ok) throw new Error();
    const scooters = await response.json();
    if (current !== request) return;
    layer.clearLayers();
    scooters.forEach(s => dot([s.lat, s.lng], '#0b7a5c', 11).on('click', () => show(s)).addTo(layer));
    notify('');
  } catch {
    if (current !== request) return;
    layer.clearLayers();
    $('card').hidden = true;
    notify('Scooter locations are unavailable. Retrying…');
  }
  timer = setTimeout(load, 10000);
}

function close() {
  $('card').hidden = true;
  clearRoute();
}

function selectCity(city) {
  $('city').value = city;
  close();
  layer.clearLayers();
  map.setView(centers[city], 15);
  load();
}

$('close').onclick = close;
$('city').onchange = () => {
  cityChosen = true;
  selectCity($('city').value);
};

$('directions').onclick = async () => {
  const target = selected;
  const info = text => { $('route').textContent = text; $('route').hidden = false; };
  if (!me) return info('Turn on location to get directions.');
  const from = me.getLatLng();
  info('Finding a walking route…');
  try {
    const response = await fetch('https://routing.openstreetmap.de/routed-foot/route/v1/driving/' +
      `${from.lng},${from.lat};${target.lng},${target.lat}?overview=full&geometries=geojson`);
    if (!response.ok) throw new Error();
    const route = (await response.json()).routes[0];
    if (target !== selected) return;
    path.setLatLngs(route.geometry.coordinates.map(([lng, lat]) => [lat, lng]));
    map.fitBounds(path.getBounds(), { paddingTopLeft: [40, 90], paddingBottomRight: [40, 260] });
    info(`${Math.round(route.distance)} m, about ${Math.ceil(route.duration / 60)} min on foot`);
  } catch {
    if (target === selected) info('No route available. Try again.');
  }
};

function goToMe() {
  if (!me) return notify('Allow location access to see where you are.');
  const here = me.getLatLng();
  const [city, center] = Object.entries(centers)
    .sort((a, b) => here.distanceTo(a[1]) - here.distanceTo(b[1]))[0];
  if (city !== $('city').value && here.distanceTo(center) < 20000) selectCity(city);
  map.setView(here, 16);
}

$('recenter').onclick = goToMe;

navigator.geolocation?.watchPosition(({ coords }) => {
  const here = L.latLng(coords.latitude, coords.longitude);
  if (me) return me.setLatLng(here);
  me = dot(here, '#1a63d8', 9).bindTooltip('You').addTo(map);
  if (!cityChosen) goToMe();
}, () => notify('Allow location access to see where you are.'), { enableHighAccuracy: true });

load();
