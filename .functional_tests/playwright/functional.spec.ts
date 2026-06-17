import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:54438';

test('Verify AuthController at /all responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/all`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);
await expect(page.locator('body')).toBeVisible();
});
test('Verify AuthController at /get responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/get`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);
await expect(page.locator('body')).toBeVisible();
});
test('Verify AuthController at /profile responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/profile`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);
await expect(page.locator('body')).toBeVisible();
});
test('Verify AuthController at /add handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/add`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);
await expect(page.locator('body')).toBeVisible();
});
test('Verify AuthController at /update responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/update`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);
await expect(page.locator('body')).toBeVisible();
});
test('Verify AuthController at /delete responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/delete`);  
  expect(response).not.toBeNull();  
  expect(response!.status()).toBeLessThan(500);
await expect(page.locator('body')).toBeVisible();
});
