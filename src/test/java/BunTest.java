import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.Bun;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {
    Bun bun =new Bun("Кунжутная",800);

    @Test
    @DisplayName ("Проверка, что getName() возвращает название булочки")
public void getNameBunSuccess (){
        String nameBun= bun.getName();
        String expectedNameBun= "Кунжутная";
        assertEquals(expectedNameBun, nameBun, "Неправильное название булочки");
    }

    @Test
    @DisplayName ("Проверка, что getPrice() возвращает стоимость булочки")
    public void getPriceBunSuccess(){
        float priceBun = bun.getPrice();
        float expectedPriceBun = 800;
        assertEquals(expectedPriceBun, priceBun, "Неверная стоимость булочки");
    }
}
