module order.threading {
    requires java.sql;
    requires order.processing;
    requires order.storage;
    requires javafaker;

    exports com.example.order.threading;
}
