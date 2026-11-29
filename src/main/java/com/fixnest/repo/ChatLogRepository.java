package com.fixnest.repo;
import com.fixnest.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ChatLogRepository extends JpaRepository<ChatLog, Long> { List<ChatLog> findTop200ByOrderByIdDesc(); }
