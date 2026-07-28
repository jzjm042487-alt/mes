
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { PipelineSectionInformationMfrmControllerService as PipelineSectionInformationMfrmControllerService1 } from '../../../services/pipelinesectioninformation_mfrm_controller';

@CommandHandlerMeta({
    commandName: 'listpageviewmodelmyback1'
})
export class Listpageviewmodelmyback1Handler extends CommandHandler {
    constructor(
        public _PipelineSectionInformationMfrmControllerService1: PipelineSectionInformationMfrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('myback', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PipelineSectionInformationMfrmControllerService1, 'myback', args, context);
        });

    }
}