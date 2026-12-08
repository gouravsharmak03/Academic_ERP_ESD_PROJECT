const API_ROOT = '/api';

function readCookie(name) {
  const entry = document.cookie.split('; ').find((item) => item.startsWith(`${name}=`));
  return entry ? decodeURIComponent(entry.substring(name.length + 1)) : null;
}

export async function initialiseCsrf() {
  const response = await fetch(`${API_ROOT}/auth/csrf`, { credentials: 'include' });
  if (!response.ok) throw new Error('Could not initialise secure session. Please refresh the page.');
  return response.json();
}

export async function apiRequest(path, options = {}) {
  const method = (options.method || 'GET').toUpperCase();
  const headers = new Headers(options.headers || {});
  if (options.body && !headers.has('Content-Type')) headers.set('Content-Type', 'application/json');
  if (!['GET', 'HEAD', 'OPTIONS', 'TRACE'].includes(method)) {
    const token = readCookie('XSRF-TOKEN');
    if (token) headers.set('X-XSRF-TOKEN', token);
  }

  const response = await fetch(`${API_ROOT}${path}`, {
    ...options,
    method,
    headers,
    credentials: 'include'
  });

  if (response.status === 401) {
    const error = new Error('Your session has expired. Please sign in again.');
    error.status = 401;
    throw error;
  }
  if (!response.ok) {
    let message = 'Something went wrong. Please try again.';
    try { message = (await response.json()).message || message; } catch { /* non-JSON response */ }
    throw new Error(message);
  }
  return response;
}

export async function getCurrentUser() {
  const response = await apiRequest('/auth/me');
  return response.json();
}

export async function getSalaryHistory() {
  const response = await apiRequest('/employee/salary');
  return response.json();
}

export async function downloadSalarySlip(id) {
  const response = await apiRequest(`/employee/salary/${id}/slip`);
  const blob = await response.blob();
  const disposition = response.headers.get('Content-Disposition') || '';
  const match = disposition.match(/filename="?([^";]+)"?/i);
  const filename = match?.[1] || `salary-slip-${id}.pdf`;
  const url = URL.createObjectURL(blob);
  const anchor = document.createElement('a');
  anchor.href = url;
  anchor.download = filename;
  document.body.appendChild(anchor);
  anchor.click();
  anchor.remove();
  URL.revokeObjectURL(url);
}

export async function logout() {
  await apiRequest('/auth/logout', { method: 'POST' });
}
