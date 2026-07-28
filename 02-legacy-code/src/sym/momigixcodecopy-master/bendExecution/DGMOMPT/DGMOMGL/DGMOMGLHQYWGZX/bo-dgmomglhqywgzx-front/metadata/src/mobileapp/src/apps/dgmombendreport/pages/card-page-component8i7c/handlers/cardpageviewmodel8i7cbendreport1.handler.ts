
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from '../../../services/dgmombendreport_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodel8i7cbendreport1'
})
export class Cardpageviewmodel8i7cbendreport1Handler extends CommandHandler {
    constructor(
        public _DGMOMBendReportMfrmControllerService1: DGMOMBendReportMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('bendreport', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/btn}', 
                '{COMMAND~/params/dispatcherDetailId}', 
                '{COMMAND~/params/benNumber}', 
                '{COMMAND~/params/scribeNumber}', 
                '{COMMAND~/params/lineationFinshNum}', 
                '{COMMAND~/params/reportQty}', 
                '{COMMAND~/params/dispatchNumber}'
                    ];
            return this.invoke(this._DGMOMBendReportMfrmControllerService1, 'bendreport', args, context);
        });

    }
}