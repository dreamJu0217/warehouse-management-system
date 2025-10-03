package com.dreamer.wms.Database.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.dreamer.wms.Database.Model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> 
{
    Optional<Item> findByQrCode(String qrCode);
}
