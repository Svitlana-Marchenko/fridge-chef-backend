CREATE TABLE ingredient (
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name        TEXT             NOT NULL,
    unit        TEXT             NOT NULL,
    category    TEXT             NOT NULL,
    pcs_to_g    DOUBLE PRECISION,
    pcs_to_ml   DOUBLE PRECISION,
    created_at  TIMESTAMP        NOT NULL DEFAULT NOW()
);

CREATE TABLE nutrition_info (
    id                UUID             PRIMARY KEY DEFAULT gen_random_uuid(),
    ingredient_id     UUID             NOT NULL REFERENCES ingredient (id) ON DELETE CASCADE,
    calories_per_100  DOUBLE PRECISION NOT NULL,
    protein_per_100   DOUBLE PRECISION NOT NULL,
    carbs_per_100     DOUBLE PRECISION NOT NULL,
    fats_per_100      DOUBLE PRECISION NOT NULL,
    fiber_per_100     DOUBLE PRECISION NOT NULL,
    sugar_per_100     DOUBLE PRECISION NOT NULL,
    UNIQUE (ingredient_id)
);

CREATE TABLE ingredient_batch (
    id             UUID             PRIMARY KEY DEFAULT gen_random_uuid(),
    ingredient_id  UUID             NOT NULL REFERENCES ingredient (id) ON DELETE CASCADE,
    quantity       DOUBLE PRECISION NOT NULL,
    expires_at     DATE,
    created_at     TIMESTAMP        NOT NULL DEFAULT NOW()
);

CREATE TABLE recipe (
    id          UUID      PRIMARY KEY DEFAULT gen_random_uuid(),
    name        TEXT      NOT NULL,
    description TEXT,
    steps       JSONB     NOT NULL DEFAULT '[]',
    is_favorite BOOLEAN   NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE recipe_ingredient (
    id             UUID             PRIMARY KEY DEFAULT gen_random_uuid(),
    recipe_id      UUID             NOT NULL REFERENCES recipe (id) ON DELETE CASCADE,
    ingredient_id  UUID             NOT NULL REFERENCES ingredient (id) ON DELETE RESTRICT,
    quantity       DOUBLE PRECISION NOT NULL,
    unit           TEXT             NOT NULL
);

CREATE TABLE meal_plan (
    id         UUID    PRIMARY KEY DEFAULT gen_random_uuid(),
    date       DATE    NOT NULL,
    meal_type  TEXT    NOT NULL,
    recipe_id  UUID    NOT NULL REFERENCES recipe (id) ON DELETE CASCADE
);

CREATE TABLE daily_log (
    id         UUID    PRIMARY KEY DEFAULT gen_random_uuid(),
    date       DATE    NOT NULL,
    meal_type  TEXT    NOT NULL,
    recipe_id  UUID    NOT NULL REFERENCES recipe (id) ON DELETE CASCADE
);

CREATE TABLE shopping_item (
    id          UUID             PRIMARY KEY DEFAULT gen_random_uuid(),
    name        TEXT             NOT NULL,
    quantity    DOUBLE PRECISION NOT NULL,
    unit        TEXT             NOT NULL,
    is_checked  BOOLEAN          NOT NULL DEFAULT FALSE,
    created_at  TIMESTAMP        NOT NULL DEFAULT NOW()
);

CREATE TABLE user_profile (
    id             UUID             PRIMARY KEY DEFAULT gen_random_uuid(),
    daily_calories DOUBLE PRECISION NOT NULL DEFAULT 0,
    daily_protein  DOUBLE PRECISION NOT NULL DEFAULT 0,
    daily_carbs    DOUBLE PRECISION NOT NULL DEFAULT 0,
    daily_fats     DOUBLE PRECISION NOT NULL DEFAULT 0,
    daily_fiber    DOUBLE PRECISION NOT NULL DEFAULT 0,
    daily_sugar    DOUBLE PRECISION NOT NULL DEFAULT 0,
    breakfast_pct  DOUBLE PRECISION NOT NULL DEFAULT 0,
    lunch_pct      DOUBLE PRECISION NOT NULL DEFAULT 0,
    dinner_pct     DOUBLE PRECISION NOT NULL DEFAULT 0
);
