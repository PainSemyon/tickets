create table if not exists tickets
(
    id varchar(36) primary key,
    origin char(3),
    origin_name varchar(50),
    destination char(3),
    destination_name varchar(50),
    departure timestamp with timezone,
    arrival timestamp with timezone,
    carrier char(2),
    stops integer,
    price integer
);