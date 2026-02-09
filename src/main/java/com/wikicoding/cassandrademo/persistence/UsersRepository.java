package com.wikicoding.cassandrademo.persistence;

import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends CassandraRepository<User, String> {
}
