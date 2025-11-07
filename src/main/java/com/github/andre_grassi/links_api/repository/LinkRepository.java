package com.github.andre_grassi.links_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.github.andre_grassi.links_api.model.Link;

public interface LinkRepository extends JpaRepository<Link, Long> {

}
