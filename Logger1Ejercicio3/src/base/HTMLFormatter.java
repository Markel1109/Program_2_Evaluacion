package base;

import java.util.logging.*;

public class HTMLFormatter extends Formatter {

	@Override
    public String format(LogRecord record) {
        return "<P>\n"+record.getMessage()+"\n</P>\n";
    }

    @Override
    public String getHead(Handler h) {
        return "<HTML>\n  <BODY> \n";
    }

    @Override
    public String getTail(Handler h) {
        return "  </BODY>\n</HTML>\n";
    }

}
