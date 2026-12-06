package cn.edu.hotel;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import cn.edu.hotel.reception.ReceptionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LateFeeTest {
  @ParameterizedTest(name = "{0} seconds at {1} cents/hour gives {2} cents")
  @CsvSource({
    "-9223372036854775808, 5000, 0",
    "-1, 5000, 0",
    "0, 5000, 0",
    "1, 5000, 5000",
    "3599, 5000, 5000",
    "3600, 5000, 5000",
    "3601, 5000, 10000",
    "7199, 99, 198",
    "7200, 99, 198",
    "7201, 99, 297",
    "86400, 1, 24",
    "86401, 0, 0",
    "9223372036854775807, 1, 2562047788015216"
  })
  void roundsPositiveTimeUpToWholeHours(long seconds, long rate, long expected) {
    assertEquals(expected, ReceptionService.lateFee(seconds, rate));
  }

  @Test
  void rejectsAnUnrepresentableAmount() {
    assertThrows(ArithmeticException.class, () -> ReceptionService.lateFee(3601, Long.MAX_VALUE));
  }
}
