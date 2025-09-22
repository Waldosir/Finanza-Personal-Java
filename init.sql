DO $$
BEGIN
    IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'tipo_pago_enum') THEN
        CREATE TYPE tipo_pago_enum AS ENUM ('EFECTIVO', 'TARJETA');
    END IF;
END$$;

CREATE TABLE IF NOT EXISTS gastos (
    id SERIAL PRIMARY KEY,
    dato_gastos VARCHAR(120) NOT NULL,
    cantidad NUMERIC(10, 2) NOT NULL,
    tipo_gasto VARCHAR(120),
    forma_pago tipo_pago_enum NOT NULL, -- Usando el nuevo tipo ENUM
    fecha DATE NOT NULL
);

