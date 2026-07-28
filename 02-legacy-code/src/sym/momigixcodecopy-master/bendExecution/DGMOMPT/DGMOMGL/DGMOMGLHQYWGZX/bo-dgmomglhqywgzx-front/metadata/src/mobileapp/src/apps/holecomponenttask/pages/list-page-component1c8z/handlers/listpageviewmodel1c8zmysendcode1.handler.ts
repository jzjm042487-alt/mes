
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from '../../../services/holecomponenttask_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodel1c8zmysendcode1'
})
export class Listpageviewmodel1c8zmysendcode1Handler extends CommandHandler {
    constructor(
        public _DGMOMBendReportMfrmControllerService1: DGMOMBendReportMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('mysendcode', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMBendReportMfrmControllerService1, 'mysendcode', args, context);
        });

    }
}