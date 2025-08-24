import java.util.*;

class csvFormatter {
    // parse CSV with quotes
    static String[][] parseCSV(String data){
        ArrayList<String[]> rows = new ArrayList<>();
        int i = 0;
        while(i<data.length()){
            ArrayList<String> fields = new ArrayList<>();
            while(i<data.length() && data.charAt(i)!='\n'){
                StringBuilder field = new StringBuilder();
                if(data.charAt(i)=='"'){ // quoted field
                    i++; // skip opening quote
                    while(i<data.length() && data.charAt(i)!='"'){
                        field.append(data.charAt(i));
                        i++;
                    }
                    i++; // skip closing quote
                } else {
                    while(i<data.length() && data.charAt(i)!=',' && data.charAt(i)!='\n'){
                        field.append(data.charAt(i));
                        i++;
                    }
                }
                fields.add(field.toString().trim());
                if(i<data.length() && data.charAt(i)==',') i++; // skip comma
            }
            i++; // skip newline
            rows.add(fields.toArray(new String[0]));
        }

        String[][] table = new String[rows.size()][];
        for(int r=0;r<rows.size();r++) table[r] = rows.get(r);
        return table;
    }

    // display table
    static void displayCSV(String[][] table){
        System.out.println("CSV Table:");
        for(String[] row : table){
            for(String f:row) System.out.print(f + "\t");
            System.out.println();
        }
    }

    // simple numeric stats
    static void stats(String[][] table){
        System.out.println("\nColumn Statistics:");
        int cols = table[0].length;
        for(int c=0;c<cols;c++){
            int sum=0, count=0;
            for(int r=1;r<table.length;r++){
                String val = table[r][c];
                boolean isNum=true;
                for(int k=0;k<val.length();k++){
                    if(!Character.isDigit(val.charAt(k))) { isNum=false; break; }
                }
                if(isNum){ sum+=Integer.parseInt(val); count++; }
            }
            if(count>0) System.out.println("Column "+c+" average: "+(sum/count));
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter CSV data (end input with empty line):");
        StringBuilder input = new StringBuilder();
        while(true){
            String line = sc.nextLine();
            if(line.isEmpty()) break;
            input.append(line).append("\n");
        }

        String[][] table = parseCSV(input.toString());
        displayCSV(table);
        stats(table);
    }
}

