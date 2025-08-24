import java.util.*;

class fileOrganizer {

    // parse filenames into name + extension
    static String[][] parseFiles(String[] files){
        String[][] info = new String[files.length][2];
        for(int i=0;i<files.length;i++){
            int dot = files[i].lastIndexOf('.');
            if(dot==-1){ info[i][0]=files[i]; info[i][1]=""; }
            else{ info[i][0]=files[i].substring(0,dot); info[i][1]=files[i].substring(dot+1); }
        }
        return info;
    }

    // categorize files based on extension
    static String[] categorize(String[][] info){
        String[] cats = new String[info.length];
        for(int i=0;i<info.length;i++){
            String ext = info[i][1].toLowerCase();
            if(ext.equals("txt") || ext.equals("doc")) cats[i]="Document";
            else if(ext.equals("jpg") || ext.equals("png")) cats[i]="Image";
            else if(ext.equals("mp3") || ext.equals("wav")) cats[i]="Audio";
            else cats[i]="Other";
        }
        return cats;
    }

    // generate new names
    static String[] rename(String[][] info, String[] cats){
        String[] newNames = new String[info.length];
        Map<String,Integer> count = new HashMap<>();
        for(int i=0;i<info.length;i++){
            String base = cats[i]+"_"+info[i][0];
            count.put(base,count.getOrDefault(base,0)+1);
            int n = count.get(base);
            if(n>1) base+="_"+n;
            if(!info[i][1].equals("")) base+="."+info[i][1];
            newNames[i]=base;
        }
        return newNames;
    }

    // display report
    static void report(String[] orig, String[] cats, String[] newNames){
        System.out.println("Original | Category | New Name");
        for(int i=0;i<orig.length;i++){
            System.out.println(orig[i]+" | "+cats[i]+" | "+newNames[i]);
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter file names (comma separated):");
        String line = sc.nextLine();
        String[] files = line.split(",");

        String[][] info = parseFiles(files);
        String[] cats = categorize(info);
        String[] newNames = rename(info,cats);

        report(files,cats,newNames);
    }
}
