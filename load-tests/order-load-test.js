import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  stages: [
    { duration: '30s', target: 50 },   // ramp up to 50 users over 30s
    { duration: '1m',  target: 50 },   // hold at 50 users for 1 minute
    { duration: '30s', target: 0 },    // ramp down to 0
  ],
  thresholds: {
    http_req_duration: ['p(95)<500'],  // 95% of requests must finish within 500ms
    http_req_failed:   ['rate<0.01'],  // less than 1% of requests can fail
  },
};

const PRODUCTS = ['iPhone 15', 'MacBook Pro', 'AirPods', 'iPad', 'Apple Watch'];
const STATUSES = ['PENDING', 'PROCESSING', 'SHIPPED'];

export default function () {
  const payload = JSON.stringify({
    name:   PRODUCTS[Math.floor(Math.random() * PRODUCTS.length)],
    status: STATUSES[Math.floor(Math.random() * STATUSES.length)],
  });

  const res = http.post('http://localhost:8080/api/v1/orders', payload, {
    headers: { 'Content-Type': 'application/json' },
  });

  check(res, {
    'status is 200': (r) => r.status === 200,
    'response has success message': (r) => r.body.includes('Order placed successfully'),
  });

  sleep(0.1);
}
