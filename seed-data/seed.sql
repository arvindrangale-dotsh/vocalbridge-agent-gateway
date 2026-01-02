-- Seed data for Agent Gateway

use  vocalbridge;
-- Tenants
INSERT INTO tenant (id, name, api_key) VALUES
(100, 'Tenant Alpha', 'tenant-key-1'),
(200, 'Tenant Beta', 'tenant-key-2');

-- Agents for Tenant Alpha
INSERT INTO agent (
  id, tenant_id, name, primary_provider, fallback_provider, system_prompt
) VALUES
(100, 100, 'Billing Bot', 'vendorA', 'vendorB', 'Handle billing and payment related queries'),
(200, 200, 'Support Bot', 'vendorB', NULL, 'Handle customer support queries');

-- Agents for Tenant Beta
INSERT INTO agent (
  id, tenant_id, name, primary_provider, fallback_provider, system_prompt
) VALUES
(300, 200, 'Invoice Bot', 'vendorA', NULL, 'Check invoice status and details');
