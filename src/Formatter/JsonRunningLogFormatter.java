package Formatter;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import model.Household;

public class JsonRunningLogFormatter implements RunningLogFormatter{
    @Override
    public String format(Household household) {
        return JSON.toJSONString(household, JSONWriter.Feature.PrettyFormat);
    }
}
