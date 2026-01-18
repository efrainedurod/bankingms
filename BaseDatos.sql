
-- ========= ms-clientes =========
CREATE TABLE IF NOT EXISTS cliente (
  id BIGSERIAL PRIMARY KEY,
  nombre VARCHAR(150) NOT NULL,
  genero VARCHAR(20) NOT NULL,
  edad INT NOT NULL,
  identificacion VARCHAR(20) NOT NULL UNIQUE,
  direccion VARCHAR(250) NOT NULL,
  telefono VARCHAR(30) NOT NULL,
  contrasena VARCHAR(200) NOT NULL,
  estado BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- ========= ms-cuentas =========
CREATE TABLE IF NOT EXISTS cliente_view (
  cliente_id BIGINT PRIMARY KEY,
  nombre VARCHAR(150) NOT NULL,
  identificacion VARCHAR(20) NOT NULL,
  estado BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS cuenta (
  id BIGSERIAL PRIMARY KEY,
  numero_cuenta VARCHAR(30) NOT NULL UNIQUE,
  tipo_cuenta VARCHAR(20) NOT NULL,
  saldo_inicial NUMERIC(18,2) NOT NULL,
  saldo_actual NUMERIC(18,2) NOT NULL,
  estado BOOLEAN NOT NULL DEFAULT TRUE,
  cliente_id BIGINT NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS movimientos (
  id BIGSERIAL PRIMARY KEY,
  fecha TIMESTAMP NOT NULL,
  tipo_movimiento VARCHAR(20) NOT NULL,
  valor NUMERIC(18,2) NOT NULL,
  saldo NUMERIC(18,2) NOT NULL,
  cuenta_id BIGINT NOT NULL REFERENCES cuenta(id),
  created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_movimientos_cuenta_fecha ON movimientos(cuenta_id, fecha);
