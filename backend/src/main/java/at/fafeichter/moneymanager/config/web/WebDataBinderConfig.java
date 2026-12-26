package at.fafeichter.moneymanager.config.web;

import at.fafeichter.moneymanager.model.enums.description_fields.DescriptionFieldOrder;
import at.fafeichter.moneymanager.model.enums.import_exceptions.ImportExceptionOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverExtendedOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverOrder;
import at.fafeichter.moneymanager.model.enums.turnovers.TurnoverType;
import at.fafeichter.moneymanager.web.converter.*;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.InitBinder;

import java.time.Month;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@ControllerAdvice
public class WebDataBinderConfig {

	@InitBinder
	public void initMonthConverter(WebDataBinder webdataBinder) {
		webdataBinder.registerCustomEditor(Month.class, new MonthConverter());
	}

	@InitBinder
	public void initTurnoverTypeConverter(WebDataBinder webdataBinder) {
		webdataBinder.registerCustomEditor(TurnoverType.class, new TurnoverTypeConverter());
	}

	@InitBinder
	public void initTurnoverOrderConverter(WebDataBinder webdataBinder) {
		webdataBinder.registerCustomEditor(TurnoverOrder.class, new TurnoverOrderConverter());
	}

	@InitBinder
	public void initTurnoverExtendedOrderConverter(WebDataBinder webdataBinder) {
		webdataBinder.registerCustomEditor(TurnoverExtendedOrder.class, new TurnoverExtendedOrderConverter());
	}

	@InitBinder
	public void initDescriptionFieldOrderConverter(WebDataBinder webdataBinder) {
		webdataBinder.registerCustomEditor(DescriptionFieldOrder.class, new DescriptionFieldOrderConverter());
	}

	@InitBinder
	public void initImportExceptionOrderConverter(WebDataBinder webdataBinder) {
		webdataBinder.registerCustomEditor(ImportExceptionOrder.class, new ImportExceptionOrderConverter());
	}
}