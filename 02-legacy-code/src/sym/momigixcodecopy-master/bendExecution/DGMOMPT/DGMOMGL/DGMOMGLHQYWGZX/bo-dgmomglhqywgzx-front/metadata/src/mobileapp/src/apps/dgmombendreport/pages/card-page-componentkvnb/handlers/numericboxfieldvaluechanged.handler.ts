
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from '../../../services/dgmombendreport_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'numericBoxFieldValueChanged'
})
export class NumericBoxFieldValueChangedHandler extends CommandHandler {
    constructor(
        public _DGMOMBendReportMfrmControllerService1: DGMOMBendReportMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('numericBoxFieldValueChanged', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/lineationFinshNum}', 
                '{COMMAND~/params/dispatchNumber}'
                    ];
            return this.invoke(this._DGMOMBendReportMfrmControllerService1, 'numericBoxFieldValueChanged', args, context);
        });

    }
}