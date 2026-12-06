package cn.edu.hotel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import cn.edu.hotel.core.BusinessException;
import cn.edu.hotel.core.Input;
import java.time.LocalDate;
import java.util.Map;
import org.junit.jupiter.api.Test;

class InputBoundaryTest {
  @Test
  void acceptsFullRangeOfDatabaseIds() {
    assertEquals(Long.MAX_VALUE, Input.id(Map.of("id", "9223372036854775807"), "id"));
    assertThrows(BusinessException.class, () -> Input.id(Map.of("id", "9223372036854775808"), "id"));
  }

  @Test
  void acceptsCanonicalDateByValue() {
    assertEquals(LocalDate.of(2028, 2, 29), Input.date(Map.of("day", "2028-02-29"), "day"));
    assertThrows(BusinessException.class, () -> Input.date(Map.of("day", "2027-02-29"), "day"));
  }
}
