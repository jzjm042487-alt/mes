
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { JsBridgeService as JsBridgeService1 } from '@farris/mobile-command-services';

@CommandHandlerMeta({
    commandName: 'cardpageviewmodelCloseWindow1'
})
export class CardpageviewmodelCloseWindow1Handler extends CommandHandler {
    constructor(
        public _JsBridgeService1: JsBridgeService1
    ) {
        super();
    }

    schedule() {
        this.addTask('closeWindow', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._JsBridgeService1, 'closeWindow', args, context);
        });

    }
}