
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { RouterService as RouterService1 } from '@farris/mobile-command-services';

@CommandHandlerMeta({
    commandName: 'GoBack1c8z'
})
export class GoBack1c8zHandler extends CommandHandler {
    constructor(
        public _RouterService1: RouterService1
    ) {
        super();
    }

    schedule() {
        this.addTask('goBack', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/params}'
                    ];
            return this.invoke(this._RouterService1, 'goBack', args, context);
        });

    }
}