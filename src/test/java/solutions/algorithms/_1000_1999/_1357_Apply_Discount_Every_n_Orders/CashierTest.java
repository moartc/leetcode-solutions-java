package solutions.algorithms._1000_1999._1357_Apply_Discount_Every_n_Orders;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class CashierTest {


    @Test
    void test1() {

        Cashier cashier = new Cashier(3, 50, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{100, 200, 300, 400, 300, 200, 100});
        double a1 = cashier.getBill(new int[]{1, 2}, new int[]{1, 2});
        double a2 = cashier.getBill(new int[]{3, 7}, new int[]{10, 10});
        double a3 = cashier.getBill(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 1, 1, 1, 1, 1, 1});
        double a4 = cashier.getBill(new int[]{4}, new int[]{10});
        double a5 = cashier.getBill(new int[]{7, 3}, new int[]{10, 10});
        double a6 = cashier.getBill(new int[]{7, 5, 3, 1, 6, 4, 2}, new int[]{10, 10, 10, 9, 9, 9, 7});
        double a7 = cashier.getBill(new int[]{2, 3, 5}, new int[]{5, 3, 2});
        Assertions.assertThat(a1).isEqualTo(500.0);
        Assertions.assertThat(a2).isEqualTo(4000.0);
        Assertions.assertThat(a3).isEqualTo(800.0);
        Assertions.assertThat(a4).isEqualTo(4000.0);
        Assertions.assertThat(a5).isEqualTo(4000.0);
        Assertions.assertThat(a6).isEqualTo(7350.0);
        Assertions.assertThat(a7).isEqualTo(2500.0);

    }
}