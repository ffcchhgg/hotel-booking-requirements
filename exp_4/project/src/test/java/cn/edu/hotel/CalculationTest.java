package cn.edu.hotel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import cn.edu.hotel.catalog.Pricing;
import java.time.LocalDate;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class CalculationTest {
  @Test
  void retainsTheNightlySnapshotUsedForItsTotal() {
    var date = LocalDate.of(2026, 12, 1);
    var selection = new Pricing.Selection(1, date, date.plusDays(1), 1, 1);
    var nights = new ArrayList<Pricing.Night>();
    nights.add(new Pricing.Night(date, 9001, 2, 1));
    var calculation = new Pricing.Calculation(1, selection, nights, 9001, "price-hash");
    nights.clear();
    assertEquals(1, calculation.nights().size());
    assertThrows(UnsupportedOperationException.class, () -> calculation.nights().clear());
  }
}
