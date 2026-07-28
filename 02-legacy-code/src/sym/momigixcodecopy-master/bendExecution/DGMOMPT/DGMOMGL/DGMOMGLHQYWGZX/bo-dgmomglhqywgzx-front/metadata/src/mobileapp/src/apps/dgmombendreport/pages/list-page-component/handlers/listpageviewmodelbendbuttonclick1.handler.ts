
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from '../../../services/dgmombendreport_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelbendbuttonClick1'
})
export class ListpageviewmodelbendbuttonClick1Handler extends CommandHandler {
    constructor(
        public _DGMOMBendReportMfrmControllerService1: DGMOMBendReportMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('bendbuttonClick', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/lineationFinshNum}', 
                '{COMMAND~/params/reportQty}'
                    ];
            return this.invoke(this._DGMOMBendReportMfrmControllerService1, 'bendbuttonClick', args, context);
        });

    }
}