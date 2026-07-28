
import {
    StaticProvider, Injector, Repository,
    ViewModel, BindingData, UIState, StateMachine, Form, ViewModelContext, COMMAND_HANDLERS_TOKEN
} from '@farris/mobile-devkit';
import { BEF_VIEWMODEL_PROVIDERS } from '@farris/mobile-bef';
import {
    LoadDataService,
    RemoveDataService,
    RouterService,
    CreateDataService,
    COMMAND_SERVICES_VIEWMODEL_PROVIDERS,
    CommandService,SaveDataService,
    CancelDataService,
    ApproveService,
    StateMachineService,
    AttachmentService,
    EditDataService,
    UpdateDataService,
    CcWorkService,
    ValidatorServices,
    BusinessAttachmentService,
    CheckDataService,
    DiscussionGroupService,
    DialogService,
    LoadingService,
    NotifyService,
    ToastService,
    JsBridgeService,
    VoVariableService,
    UIDataService
} from '@farris/mobile-command-services';
import { ModelRepository } from '../../models/model.repository'
import { PlanToDispatchWorkMfrmControllerService as PlanToDispatchWorkMfrmControllerService1 } from "../../services/plantodispatchwork_mfrm_controller";

import { ChildListDgmomhqybzbgdmxComponentForm } from "./child-list-dgmomhqybzbgdmx-component.form";
import { ChildListDgmomhqybzbgdmxComponentUIState } from "./child-list-dgmomhqybzbgdmx-component.uistate";
import { ChildListDgmomhqybzbgdmxComponentViewModel } from "./child-list-dgmomhqybzbgdmx-component.viewmodel";
import { OpenChildCardAndEditFordgmomhqybzbgdmxHandler } from "./handlers/openchildcardandeditfordgmomhqybzbgdmx.handler";
import { RemoveChildFordgmomhqybzbgdmxHandler } from "./handlers/removechildfordgmomhqybzbgdmx.handler";
import { ChangeReportFieldValued9feHandler } from "./handlers/changereportfieldvalued9fe.handler";
import {ChildListDgmomhqybzbgdmxComponentBindingData} from "./child-list-dgmomhqybzbgdmx-component.bindingdata";

export const ChildListDgmomhqybzbgdmxComponentProvider: StaticProvider[] = [
    { provide: Repository, useExisting: ModelRepository, deps: []},
    { provide: BindingData, useClass: ChildListDgmomhqybzbgdmxComponentBindingData, deps: []},
    { provide: UIState, useClass: ChildListDgmomhqybzbgdmxComponentUIState, deps: []},
    { provide: Form, useClass: ChildListDgmomhqybzbgdmxComponentForm, deps: [ViewModelContext ] },
    { provide: ViewModel, useClass: ChildListDgmomhqybzbgdmxComponentViewModel, deps: [Injector] },
    { provide: COMMAND_HANDLERS_TOKEN, useClass: OpenChildCardAndEditFordgmomhqybzbgdmxHandler, deps: [RouterService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveChildFordgmomhqybzbgdmxHandler, deps: [RemoveDataService], multi: true},
    { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangeReportFieldValued9feHandler, deps: [PlanToDispatchWorkMfrmControllerService1], multi: true},
    { provide: PlanToDispatchWorkMfrmControllerService1, useClass: PlanToDispatchWorkMfrmControllerService1, deps: [ViewModelContext]},
].concat(COMMAND_SERVICES_VIEWMODEL_PROVIDERS).concat(BEF_VIEWMODEL_PROVIDERS);