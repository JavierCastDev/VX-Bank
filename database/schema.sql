CREATE TYPE "transaction_type" AS ENUM (
  'FUNDING',
  'TRANSFER'
);

CREATE TABLE "users" (
  "id" uuid PRIMARY KEY,
  "email" varchar UNIQUE NOT NULL,
  "password_hash" varchar NOT NULL,
  "first_name" varchar NOT NULL,
  "last_name" varchar NOT NULL,
  "phone" varchar,
  "created_at" timestamp DEFAULT (now()),
  "updated_at" timestamp DEFAULT (now())
);

CREATE TABLE "accounts" (
  "id" uuid PRIMARY KEY,
  "user_id" uuid NOT NULL,
  "account_number" varchar(10) UNIQUE NOT NULL,
  "balance" decimal(15,2) NOT NULL DEFAULT 0,
  "created_at" timestamp DEFAULT (now()),
  "updated_at" timestamp DEFAULT (now())
);

CREATE TABLE "transactions" (
  "id" uuid PRIMARY KEY,
  "source_account_id" uuid,
  "destination_account_id" uuid NOT NULL,
  "amount" decimal(15,2) NOT NULL,
  "type" transaction_type NOT NULL,
  "description" varchar,
  "created_at" timestamp DEFAULT (now())
);

COMMENT ON COLUMN "users"."id" IS 'Identificador único global de seguridad';

COMMENT ON COLUMN "accounts"."user_id" IS 'Relación uno a muchos con usuarios';

COMMENT ON COLUMN "accounts"."account_number" IS 'Número de cuenta único de 10 dígitos';

COMMENT ON COLUMN "accounts"."balance" IS 'Tipo decimal para evitar errores de redondeo';

COMMENT ON COLUMN "transactions"."source_account_id" IS 'Cuenta que envía. Null si es un fondeo inicial';

COMMENT ON COLUMN "transactions"."destination_account_id" IS 'Cuenta que recibe los fondos';

COMMENT ON COLUMN "transactions"."created_at" IS 'Fecha inmutable del movimiento';

ALTER TABLE "accounts" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") ON DELETE CASCADE DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "transactions" ADD FOREIGN KEY ("source_account_id") REFERENCES "accounts" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "transactions" ADD FOREIGN KEY ("destination_account_id") REFERENCES "accounts" ("id") DEFERRABLE INITIALLY IMMEDIATE;
