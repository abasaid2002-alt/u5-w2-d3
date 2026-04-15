package abanobsaid.u5_w2_d3.repositories;

import abanobsaid.u5_w2_d3.entities.BlogPost;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BlogPostsRepository extends JpaRepository<BlogPost, UUID> {
}