import java.util.*;
class one {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);
        System.out.println(map);
        System.out.println(map.size());
    }
}

class two {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);
        System.out.println(map.get("Aida"));
        System.out.println(map.get("Mira"));
        if(map.containsKey("Mira")){
            System.out.println("found");
        }else{
            System.out.println("not found");
        }
    }
}

class three {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);
        Integer old=map.put("Dana",80);
        System.out.println("Old: "+old);
        System.out.println(map);
    }
}

class four{
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Azat",92);
        map.put("Dana",77);
        Integer r1=map.remove("Azat");
        System.out.println(r1!=null);
        Integer r2=map.remove("noname");
        System.out.println(r2!=null);
    }
}

class five {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        System.out.println(map.isEmpty());
        map.clear();
        System.out.println(map.isEmpty());
    }
}


class six {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Dana",80);
        int v=map.getOrDefault("Mira",-1);
        if(v==-1) System.out.println("not found");
        else System.out.println(v);
    }
}

class seven{
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.putIfAbsent("Aida",90);
        map.putIfAbsent("Mira",88);
        System.out.println(map);
    }
}

class eight{
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        boolean b=map.replace("Aida",85,86);
        System.out.println(b);
        map.replace("Aida",91);
        map.replace("noName",50);
        System.out.println(map);
    }
}

class NiNe {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Dana",80);
        map.put("Mira",88);
        for(String k:map.keySet()){
            System.out.println(k);
        }
        for(int v:map.values()){
            System.out.println(v);
        }
        for(Map.Entry<String,Integer> e:map.entrySet()){
            System.out.println(e.getKey()+"="+e.getValue());
        }
    }
}

class tenandeleven {
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Dana",80);
        map.put("Mira",88);
        int c=0;
        for(int v:map.values()){
            if(v>=80)c++;
        }
        System.out.println(">=80: "+c);
        int max=0;
        String name="";
        for(Map.Entry<String,Integer> e:map.entrySet()){
            if(e.getValue()>max){
                max=e.getValue();
                name=e.getKey();
            }
        }
        System.out.println(name+" "+max);
    }
}

class twelve{
    public static void main(String[] args){
        String text="Java is fun and Java is powerful and fun";
        String[] arr=text.toLowerCase().split(" ");
        HashMap<String,Integer> map=new HashMap<>();
        for(String w:arr){
            int val=map.getOrDefault(w,0);
            map.put(w,val+1);
        }
        System.out.println(map);
    }
}

class thirteen{
    public static void main(String[] args){
        String s="Missisippi";
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int val=map.getOrDefault(c,0);
            map.put(c,val+1);
        }
        System.out.println(map);
    }
}

class fourteen{
    public static void main(String[] args){
        String[] arr={"hi","book","java","sun","loop","map"};
        HashMap<Integer,ArrayList<String>> map=new HashMap<>();
        for(String w:arr){
            int len=w.length();
            if(!map.containsKey(len)){
                map.put(len,new ArrayList<>());
            }
            map.get(len).add(w);
        }
        System.out.println(map);
    }
}

class fifteen{
    public static void main(String[] args){
        String s="swiss";
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            int val=map.getOrDefault(c,0);
            map.put(c,val+1);
        }
        for(int i=0;i<s.length();i++){
            if(map.get(s.charAt(i))==1){
                System.out.println(s.charAt(i));
                return;
            }
        }
        System.out.println("none");
    }
}

class sixteen{
    public static void main(String[] args){
        int[] nums={2,7,11,15};
        int target=9;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int need=target-nums[i];
            if(map.containsKey(need)){
                System.out.println(map.get(need)+" "+i);
                return;
            }
            map.put(nums[i],i);
        }
        System.out.println("no pair");
    }
}

class seventeen{
    public static void main(String[] args){
        String[] arr={"apple","banana","apple","orange","banana","kiwi"};
        HashMap<String,Integer> map=new HashMap<>();
        for(String w:arr){
            int val=map.getOrDefault(w,0);
            map.put(w,val+1);
        }
        for(Map.Entry<String,Integer> e:map.entrySet()){
            if(e.getValue()==1)
                System.out.println("unique:"+e.getKey());
            if(e.getValue()>1)
                System.out.println("dublicate:"+e.getKey()+" "+e.getValue());
        }
    }
}

class eighteen{
    public static void main(String[] args){
        HashMap<String,Integer> m1=new HashMap<>();
        HashMap<String,Integer> m2=new HashMap<>();
        m1.put("Aida",85);
        m1.put("Dana",80);
        m2.put("Dana",80);
        m2.put("Aida",85);
        System.out.println(m1.equals(m2));
        System.out.println(m1.hashCode());
        System.out.println(m2.hashCode());
    }
}

class nineteen{
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Dana",50);
        map.put("Mira",40);
        Iterator<Map.Entry<String,Integer>> it=map.entrySet().iterator();
        while(it.hasNext()){
            Map.Entry<String,Integer> e=it.next();
            if(e.getValue()<60){
                it.remove();
            }
        }
        System.out.println(map);
    }
}

class twenty{
    public static void main(String[] args){
        HashMap<String,Integer> s1=new HashMap<>();
        HashMap<String,Integer> s2=new HashMap<>();
        s1.put("Aida",40);
        s1.put("Azat",35);
        s1.put("Dana",50);
        s2.put("Azat",10);
        s2.put("Dana",5);
        s2.put("Mira",45);
        for(Map.Entry<String,Integer> e:s2.entrySet()){
            s1.merge(e.getKey(),e.getValue(),Integer::sum);
        }
        System.out.println(s1);
    }
}

class twentyone{
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("Aida",85);
        map.put("Dana",85);
        map.put("Mira",90);
        HashMap<Integer,ArrayList<String>> res=new HashMap<>();
        for(Map.Entry<String,Integer> e:map.entrySet()){
            int score=e.getValue();
            if(!res.containsKey(score)){
                res.put(score,new ArrayList<>());
            }
            res.get(score).add(e.getKey());
        }
        System.out.println(res);
    }
}

class twentytwo{
    public static void main(String[] args){
        String text="java is fun java is cool java cool";
        String[] arr=text.split(" ");
        HashMap<String,Integer> map=new HashMap<>();
        for(String w:arr){
            int val=map.getOrDefault(w,0);
            map.put(w,val+1);
        }
        String w1="",w2="";
        int m1=0,m2=0;
        for(Map.Entry<String,Integer> e:map.entrySet()){
            if(e.getValue()>m1){
                m2=m1;
                w2=w1;
                m1=e.getValue();
                w1=e.getKey();
            }
            else if(e.getValue()>m2){
                m2=e.getValue();
                w2=e.getKey();
            }
        }
        System.out.println(w1+" "+m1);
        System.out.println(w2+" "+m2);
    }
}