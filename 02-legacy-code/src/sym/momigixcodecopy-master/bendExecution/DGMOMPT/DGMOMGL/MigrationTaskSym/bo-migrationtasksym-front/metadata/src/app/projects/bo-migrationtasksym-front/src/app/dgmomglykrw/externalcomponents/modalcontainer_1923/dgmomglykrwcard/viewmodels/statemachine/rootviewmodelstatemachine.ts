
import { Injectable } from '@angular/core';
import { StateMachine, State, NgState, RenderState, NgRenderState, Action, NgAction } from '@farris/devkit';

@Injectable()
export class Modalcontainer1923dgmomglykrwcardRootViewmodelStateMachine extends StateMachine {

    @NgState({ name:"新增"})
    add: State;

    @NgState({
        initialState: true,
        name: "初始"  
    })
    init: State;

    @NgState({ name:"编辑"})
    edit: State;

    @NgRenderState({
        render: (context: any) => context.state === 'init'
    })
    canRemove: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'add' || context.state === 'edit'
    })
    editable: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'init'
    })
    canEdit: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'add' || context.state === 'edit'
    })
    canRemoveDetail: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'init'
    })
    canAdd: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'add' || context.state === 'edit'
    })
    canSave: RenderState;

    @NgRenderState({
        render: (context: any) => context.getData('{DATA~/#{root-component}/momGenerationMethod}') === '1'
    })
    pagedisabled: RenderState;

    @NgRenderState({
        render: (context: any) => context.state === 'add' || context.state === 'edit'
    })
    canCancel: RenderState;

    @NgRenderState({
        render: (context: any) => (context.state === 'add' && context.getData('{DATA~/root-component/momGenerationMethod}') !== '1') || (context.state === 'edit' && context.getData('{DATA~/root-component/momGenerationMethod}') !== '1')
    })
    canAddDetail: RenderState;

    @NgAction({
        transitTo: 'init'
    })
    Cancel: Action;

    @NgAction({
        transitTo: 'add'
    })
    Create: Action;

    @NgAction({
        transitTo: 'edit'
    })
    Edit: Action;

    @NgAction({
        transitTo: 'init'
    })
    Save: Action;

}