package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back;

import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: Main
 * @projectName code
 * @Description TODO
 * @date 2023年11月30日 10:11
 */
@Slf4j
public class Main {
    public static void main(String[] args) {
       /* List<Item> items = Arrays.asList(
                new Item("2024-11-02", 10),
                new Item("2024-09-02", 20),
                new Item("2024-05-02", 30),
                new Item("2024-02-02", 40),
                new Item("2024-02-02", 2),
                new Item("2024-12-02", 10),
                new Item("2024-12-03", 22),
                new Item("2024-12-03", 10),
                new Item("2024-12-03", 20)
        );
        List<Item> items1 = items.subList(5, items.size());
        System.out.println(items1);*/
       /* int i=-10;
        System.out.println(-i);*/

        // 分组并根据key排序
//        Map<String, List<Item>> groupedItems = items.stream()
//                .collect(Collectors.groupingBy(Item::getName, TreeMap::new, Collectors.toList()));
        // 分组并对每个分组的value进行排序
        /*Map<String, List<Item>> groupedAndSorted = items.stream()
                .collect(Collectors.groupingBy(
                        Item::getName, TreeMap::new,                                // 分组的key
                        Collectors.collectingAndThen(                  // 对分组结果进行进一步处理
                                Collectors.toList(),                       // 先分组
                                list -> list.stream()                      // 对每个分组的list进行流处理
                                        .sorted(Comparator.comparingInt(Item::getQuantity)) // 排序
                                        .collect(Collectors.toList())  // 收集排序后的结果
                        )
                ));
        groupedAndSorted.forEach((k, v) -> System.out.println(k + " -> " + v));*/

        /*String code = "    aa   ";
        code = code.replaceAll(" ", "");
        System.out.println(code);*/

//        JdkSerializationRedisSerializer

        /*String componentDrawingName = "[47.701050.048239]管段";
        //[47.701050.048239]管段
        if (StringUtils.isNotBlank(componentDrawingName) && componentDrawingName.startsWith("[") && componentDrawingName.contains("]")) {
            String substring = componentDrawingName.replaceAll("\\[","").substring(0,componentDrawingName.indexOf("]") - 1);
            System.out.println(substring);
        }*/

        String c = "12";
        c = c.contains(".") ? c.substring(0, c.lastIndexOf(".")) : c;
        BigDecimal bigDecimal = new BigDecimal(c);
        System.out.println(bigDecimal);
    }

    static class Item {
        private String name;
        private int quantity;

        public Item(String name, int quantity) {
            this.name = name;
            this.quantity = quantity;
        }

        public String getName() {
            return name;
        }

        public int getQuantity() {
            return quantity;
        }

        @Override
        public String toString() {
            return "Item{" +
                    "name='" + name + '\'' +
                    ", quantity=" + quantity +
                    '}';
        }
    }
}
