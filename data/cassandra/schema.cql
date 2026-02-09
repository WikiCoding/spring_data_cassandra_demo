CREATE KEYSPACE if not exists users_keyspace WITH replication = {'class': 'SimpleStrategy', 'replication_factor' : 1} AND durable_writes = true;

CREATE TABLE IF NOT EXISTS users_keyspace.users (user_id text, first_name text, PRIMARY KEY (user_id));