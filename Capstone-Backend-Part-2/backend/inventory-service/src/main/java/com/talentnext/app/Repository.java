package com.talentnext.app;
import org.springframework.data.jpa.repository.*; import jakarta.persistence.LockModeType; import java.util.*; import org.springframework.data.repository.query.Param;
public interface Repository extends JpaRepository<Stock,Long> { @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select s from Stock s where s.id=:id") Optional<Stock> lock(@Param("id") long id); }