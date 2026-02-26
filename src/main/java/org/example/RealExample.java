package org.example;

import java.util.List;
import java.util.stream.Collectors;

public class RealExample {

    class order{
        List<Item> items;

        public List<Item> getItems() {
            return items;
        }

        public void setItems(List<Item> items) {
            this.items = items;
        }
    }
    class Item{
        String name;
        public String getName(){
            return name;
        }
    }
    public class orderService{
        public List<Item> getAllItem(List<order> orders){
            return orders.stream()
                    .flatMap(o->o.getItems().stream())
                    .collect(Collectors.toList());
        }

    }

    public static void main(String args[]){


    }
}
