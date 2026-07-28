
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from '../../../services/dgmombendreport_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodelkvnbnumericBoxFieldreport1'
})
export class CardpageviewmodelkvnbnumericBoxFieldreport1Handler extends CommandHandler {
    constructor(
        public _DGMOMBendReportMfrmControllerService1: DGMOMBendReportMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('numericBoxFieldreport', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/lineationFinshNum}', 
                '{COMMAND~/params/dispatchNumber}', 
                '{COMMAND~/params/btn}', 
                '{COMMAND~/params/dispatcherDetailId}', 
                '{COMMAND~/params/benNumber}', 
                '{COMMAND~/params/scribeNumber}'
                    ];
            return this.invoke(this._DGMOMBendReportMfrmControllerService1, 'numericBoxFieldreport', args, context);
        });

    }
}