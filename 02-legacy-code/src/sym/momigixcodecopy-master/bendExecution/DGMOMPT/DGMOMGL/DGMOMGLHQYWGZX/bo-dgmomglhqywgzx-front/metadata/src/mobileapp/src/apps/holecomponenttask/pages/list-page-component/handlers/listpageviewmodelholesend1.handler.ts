
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { DGMOMBendReportMfrmControllerService as DGMOMBendReportMfrmControllerService1 } from '../../../services/holecomponenttask_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelholesend1'
})
export class Listpageviewmodelholesend1Handler extends CommandHandler {
    constructor(
        public _DGMOMBendReportMfrmControllerService1: DGMOMBendReportMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('holesend', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/momHoleAssemblyNo}'
                    ];
            return this.invoke(this._DGMOMBendReportMfrmControllerService1, 'holesend', args, context);
        });

    }
}