class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String>store=new HashSet<>();
        for(int i=0;i<emails.length;i++){
        String[]temp=emails[i].split("@");
        String local=temp[0];
        String domain=temp[1];
        local=local.replace(".","");
        local=local.split("\\+")[0];
        store.add(local+"@"+domain);
        }
        return store.size();
    }
}