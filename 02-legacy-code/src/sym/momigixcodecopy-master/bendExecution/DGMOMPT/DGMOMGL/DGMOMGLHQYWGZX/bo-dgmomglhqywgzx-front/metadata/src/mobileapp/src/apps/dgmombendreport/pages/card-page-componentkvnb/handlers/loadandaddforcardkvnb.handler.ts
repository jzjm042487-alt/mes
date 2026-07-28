
import { CommandHandler, CommandHandlerMeta, CommandContext } from '@farris/mobile-devkit';
import { StateMachineService } from '@farris/mobile-command-services';
import { CreateDataService } from '@farris/mobile-command-services';

import { ValidatorServices as ValidatorServices1 } from '@farris/mobile-command-services';
import { StateMachineService as StateMachineService1 } from '@farris/mobile-command-services';
import { CreateDataService as CreateDataService1 } from '@farris/mobile-command-services';

@CommandHandlerMeta({
    commandName: 'LoadAndAddForCardkvnb'
})
export class LoadAndAddForCardkvnbHandler extends CommandHandler {
    constructor(
        public _ValidatorServices1: ValidatorServices1,
        public _StateMachineService1: StateMachineService1,
        public _CreateDataService1: CreateDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('resetFieldsValidate', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/fields}', 
                '{COMMAND~/params/viewModelId}'
                    ];
            return this.invoke(this._ValidatorServices1, 'resetFieldsValidate', args, context);
        });

        this.addTask('clearValidationChildResult', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._ValidatorServices1, 'clearValidationChildResult', args, context);
        });

        this.addTask('create', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CreateDataService1, 'create', args, context);
        });

        this.addTask('executeAction', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'executeAction', args, context);
        });

        this.addLink('resetFieldsValidate', 'clearValidationChildResult', `1==1`);
        this.addLink('clearValidationChildResult', 'create', `1==1`);
        this.addLink('create', 'executeAction', `1==1`);
    }
}