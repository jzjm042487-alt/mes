
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { MomReportingEquappMfrmControllerService as MomReportingEquappMfrmControllerService1 } from '../../../services/momreportingequapp_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelmyload1'
})
export class Listpageviewmodelmyload1Handler extends CommandHandler {
    constructor(
        public _MomReportingEquappMfrmControllerService1: MomReportingEquappMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myload', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._MomReportingEquappMfrmControllerService1, 'myload', args, context);
        });

    }
}