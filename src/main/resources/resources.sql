create table if not exists person (
    id serial primary key,
    name varchar,
    address varchar,
    salary double precision,
    age int
);

