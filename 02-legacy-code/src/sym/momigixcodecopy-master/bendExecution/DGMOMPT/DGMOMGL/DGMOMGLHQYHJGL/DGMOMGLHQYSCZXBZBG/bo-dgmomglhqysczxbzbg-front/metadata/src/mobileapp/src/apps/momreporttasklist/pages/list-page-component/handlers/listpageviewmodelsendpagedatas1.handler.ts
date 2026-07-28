
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { MomReportTaskListMfrmControllerService as MomReportTaskListMfrmControllerService1 } from '../../../services/momreporttasklist_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelsendPageDatas1'
})
export class ListpageviewmodelsendPageDatas1Handler extends CommandHandler {
    constructor(
        public _MomReportTaskListMfrmControllerService1: MomReportTaskListMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('sendPageDatas', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._MomReportTaskListMfrmControllerService1, 'sendPageDatas', args, context);
        });

    }
}