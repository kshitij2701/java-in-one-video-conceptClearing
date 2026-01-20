package com.ok.javainonevideo.stringVSstringBuilderVSstringBuffer.understandingstringBuilder;

// mutability and performance chaiye toh stringBuilder
public class Test {
    public static void main(String[] args) {

        String str = "Hello";
//        str.concat("World");
        // strings are immutable , balki ek nayi string ban jayegi
        String str2 = str.concat(" World");
        System.out.println(str2);


        // this below code will create thousands of temporary string and
        // each iteration of loop its assigning value of that temporary string to result string
        // which can lead to poor performance , memory bhi bada rha hai
        String result = "";
        for(int i = 0; i < 1000; i++){
            result += " hello ji ";
        }
        System.out.println(result);

        // use of StringBuilder , method chaining supported here and performance achii hogi aur memory efficient bhi.
        // but not thread safe
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        sb.toString();
        System.out.println(sb);




    }
}
