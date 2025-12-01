package ni.edu.uam.MiPrimerReporte.acciones;

import java.math.*;
import java.time.*;
import java.util.Map;

import javax.persistence.*;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import org.openxava.actions.JasperReportBaseAction;
import org.openxava.annotations.*;
import org.openxava.model.*;

import lombok.*;


public class PrintMyCustomReportAction extends JasperReportBaseAction {
    @Override
    protected JRDataSource getDataSource() throws Exception {
        return new JREmptyDataSource();
    }

    @Override
    protected String getJRXML() throws Exception {
        return "MyCustomReport.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        return null;
    }
	
}
