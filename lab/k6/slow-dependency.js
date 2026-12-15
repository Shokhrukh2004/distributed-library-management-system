import http from 'k6/http';
import { check } from 'k6';

const BASE = 'http://localhost:8080/api/books';

export const options = {
  scenarios: {
    detail_users: {                 // these call cover-service
      executor: 'constant-vus',
      vus: 250,
      duration: '60s',
      exec: 'details',
    },
    list_users: {                   // these don't
      executor: 'constant-vus',
      vus: 10,
      duration: '50s',
      startTime: '10s',
      exec: 'list',
    },
  },
  thresholds: {                     // only so k6 prints each group separately
    'http_req_duration{scenario:detail_users}': ['p(95)<100000'],
    'http_req_duration{scenario:list_users}': ['p(95)<100000'],
  },
};

export function details() {
  const res = http.get(`${BASE}/1`);
  check(res, { 'details 200': (r) => r.status === 200 });
}

export function list() {
  const res = http.get(BASE);
  check(res, { 'list 200': (r) => r.status === 200 });
}