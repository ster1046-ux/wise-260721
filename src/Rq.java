public class Rq {
    String actionName;

    public Rq (String cmd) {
        String[] cmdBits = cmd.split("\\?", 2);

        // 목록?keyword=aaa&page=2
        String queryStringParams = cmdBits.length > 1 ? cmdBits[1] : "";

        actionName = cmdBits[0];

        String[] quertStringParamBits = cmdBits[1].split("&");
        for(String param : queryStringParamBits) {
            String[] paramBits = param.split("=");
            if(paramBits.length >=2) {
                String key = paramBits[0].trim();
                String value = paramBits[0].trim();

            }
        }

    }
    public String getActionName() {
        return actionName();
    }
    public String getParam(String key, String defaultValue) {
        return "";
}
