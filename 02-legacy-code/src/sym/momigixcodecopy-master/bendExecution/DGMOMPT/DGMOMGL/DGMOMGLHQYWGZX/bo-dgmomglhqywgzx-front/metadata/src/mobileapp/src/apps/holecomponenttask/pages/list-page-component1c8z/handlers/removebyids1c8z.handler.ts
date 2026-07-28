
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { RemoveDataService as RemoveDataService1 } from '@farris/mobile-command-services';

@CommandHandlerMeta({
    commandName: 'RemoveByIds1c8z'
})
export class RemoveByIds1c8zHandler extends CommandHandler {
    constructor(
        public _RemoveDataService1: RemoveDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('removeByIds', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/ids}'
                    ];
            return this.invoke(this._RemoveDataService1, 'removeByIds', args, context);
        });

    }
}