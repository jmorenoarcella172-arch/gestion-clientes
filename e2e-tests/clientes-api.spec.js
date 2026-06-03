const { test, expect } = require('@playwright/test');

const BASE = 'http://localhost:8080/api/clientes';

test('crear y obtener cliente via API', async ({ request }) => {
    // Crear
    const crear = await request.post(BASE, {
        data: {
            nombre: 'Test Playwright',
            email: 'playwright@test.com',
            telefono: '3000000000'
        }
    });
    expect(crear.status()).toBe(201);
    const cliente = await crear.json();
    expect(cliente.nombre).toBe('Test Playwright');

    // Obtener
    const obtener = await request.get(`${BASE}/${cliente.id}`);
    expect(obtener.status()).toBe(200);

    // Limpiar
    const eliminar = await request.delete(`${BASE}/${cliente.id}`);
    expect(eliminar.status()).toBe(204);
});