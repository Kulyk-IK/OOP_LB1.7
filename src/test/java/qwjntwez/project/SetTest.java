package qwjntwez.project;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SetTest {
    private Set setA;
    private Set setB;

    @BeforeEach
    public void setUp() {
        setA = new Set();
        setB = new Set();
    }

    @Test
    public void testAssociation() {
        // A = {1, 5, 10}
        setA.setBit(1);
        setA.setBit(5);
        setA.setBit(10);

        // B = {5, 10, 20}
        setB.setBit(5);
        setB.setBit(10);
        setB.setBit(20);

        Set result = setA.association(setB);

        // A ∪ B = {1, 5, 10, 20}
        BitString expected = new BitString(0, 0);
        expected.setLow((1 << 0) | (1 << 4) | (1 << 9) | (1 << 19));

        Assertions.assertEquals(expected.getHigh(), result.getBitString().getHigh());
        Assertions.assertEquals(expected.getLow(), result.getBitString().getLow());
    }
}