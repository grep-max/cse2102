package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SimpleModelsTest {

    @Test
    void countStartsAtZero() {
        Count c = new Count();
        assertEquals(0, c.getCount());
        c.count++;
        assertEquals(1, c.getCount());
    }

    @Test
    void myStringHoldsValue() {
        MyString m = new MyString();
        assertNull(m.getMyString());
        m.setMyString("hi");
        assertEquals("hi", m.getMyString());
    }

    @Test
    void greetingHoldsValues() {
        Greeting g = new Greeting();
        g.setId(7);
        g.setContent("hello");
        assertEquals(7, g.getId());
        assertEquals("hello", g.getContent());
    }
}
