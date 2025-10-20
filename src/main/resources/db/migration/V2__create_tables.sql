CREATE TABLE technologies (
    id UUID PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(90) NOT NULL
);

CREATE TABLE capability_technologies (
    id UUID PRIMARY KEY,
    technology_id UUID NOT NULL,
    capability_id UUID NOT NULL,
    CONSTRAINT fk_technology FOREIGN KEY (technology_id) REFERENCES technologies(id) ON DELETE CASCADE,
    UNIQUE (technology_id, capability_id)
);

