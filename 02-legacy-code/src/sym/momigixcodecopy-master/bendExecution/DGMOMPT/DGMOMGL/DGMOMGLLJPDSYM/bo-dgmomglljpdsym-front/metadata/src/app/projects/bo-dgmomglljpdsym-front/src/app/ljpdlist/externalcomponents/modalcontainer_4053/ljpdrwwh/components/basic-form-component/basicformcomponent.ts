
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer4053ljpdrwwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDRepository } from '../../models/dgmomglsymljpdrepository';
import { Modalcontainer4053ljpdrwwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer4053ljpdrwwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer4053ljpdrwwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer4053ljpdrwwhmomEmployeeMomEmployeeNameBeforeShowHandler } from '../../viewmodels/handlers/momemployeemomemployeenamebeforeshowhandler';
import { Modalcontainer4053ljpdrwwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShowHandler } from '../../viewmodels/handlers/momreservoirareamomreservoirareamomreservoirareanamebeforeshowhandler';
import { Modalcontainer4053ljpdrwwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler } from '../../viewmodels/handlers/momgoodsallocationmomgoodsallocationmomgoodsallocationbeforeshowhandler';
import { Modalcontainer4053ljpdrwwhmomPartIdBeforeShowHandler } from '../../viewmodels/handlers/mompartidbeforeshowhandler';
import { LJPDRWWHFrmControllerService as LJPDRWWHFrmControllerService1 } from '../../services/ljpdrwwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJPDRWWH-bqzb-component_ljpdrwwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDRepository },
        Modalcontainer4053ljpdrwwhLangService,
        { provide: NAMESPACE, useValue: 'LJPDRWWH-bqzb-component_ljpdrwwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer4053ljpdrwwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer4053ljpdrwwhBasicFormViewmodelUIState },
        LJPDRWWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer4053ljpdrwwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4053ljpdrwwhmomEmployeeMomEmployeeNameBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4053ljpdrwwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4053ljpdrwwhmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShowHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4053ljpdrwwhmomPartIdBeforeShowHandler, multi: true },
]
})
export class Modalcontainer4053ljpdrwwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05')
    momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05: LookupGridComponent;
            
    @ViewChild('momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1')
    momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1: LookupGridComponent;
            
    @ViewChild('momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9')
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9: LookupGridComponent;
            
    @ViewChild('momPartId_d5e643c0_eusa')
    momPartId_d5e643c0_eusa: LookupGridComponent;
            
    @ViewChild('momEmployee_MomEmployee_Name_f010ebf5_k8k8')
    momEmployee_MomEmployee_Name_f010ebf5_k8k8: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer4053ljpdrwwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer4053ljpdrwwhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        this.componentManagerService.appendControl('momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05', this.momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05);
        this.componentManagerService.appendControl('momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1', this.momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1);
        this.componentManagerService.appendControl('momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9', this.momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9);
        this.componentManagerService.appendControl('momPartId_d5e643c0_eusa', this.momPartId_d5e643c0_eusa);
        this.componentManagerService.appendControl('momEmployee_MomEmployee_Name_f010ebf5_k8k8', this.momEmployee_MomEmployee_Name_f010ebf5_k8k8);
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    momReservoirAreaMomReservoirAreaMomReservoirAreaName5d09b9ca3fk1LookupPicking = (data) => {
        return this.viewModel.momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow.call(this, data);
    }; 
    momGoodsAllocationMomGoodsAllocationMomGoodsAllocationF5e39b5eDyc9LookupPicking = (data) => {
        return this.viewModel.momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow.call(this, data);
    }; 
    momPartIdD5e643c0EusaLookupPicking = (data) => {
        return this.viewModel.momPartIdBeforeShow.call(this, data);
    }; 
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_4053_ljpdrwwh_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_4053_ljpdrwwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseIdMomWarehouseIdMomWarehouseName5a1554dfkh05DialogTitle = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05/dialogTitle", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05_PlaceHolder = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_5a1554df_kh05QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomReservoirAreaMomReservoirAreaMomReservoirAreaName5d09b9ca3fk1DialogTitle = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1/dialogTitle", this.lang, "");
    momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1_PlaceHolder = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1/placeHolder", this.lang, "");
    momReservoirArea_MomReservoirArea_MomReservoirAreaName_5d09b9ca_3fk1QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomGoodsAllocationMomGoodsAllocationMomGoodsAllocationf5e39b5edyc9DialogTitle = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9/dialogTitle", this.lang, "");
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9_PlaceHolder = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9/placeHolder", this.lang, "");
    momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_f5e39b5e_dyc9QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomPartIdd5e643c0eusaDialogTitle = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momPartId_d5e643c0_eusa/dialogTitle", this.lang, "");
    momPartId_d5e643c0_eusa_PlaceHolder = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momPartId_d5e643c0_eusa/placeHolder", this.lang, "");
    momPartId_d5e643c0_eusaQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomEmployeeMomEmployeeNamef010ebf5k8k8DialogTitle = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momEmployee_MomEmployee_Name_f010ebf5_k8k8/dialogTitle", this.lang, "");
    momEmployee_MomEmployee_Name_f010ebf5_k8k8_PlaceHolder = this.langService.transform("modalcontainer_4053_ljpdrwwh_LookupEdit/momEmployee_MomEmployee_Name_f010ebf5_k8k8/placeHolder", this.lang, "");
    momEmployee_MomEmployee_Name_f010ebf5_k8k8QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momCode_f0529325_0urd_PlaceHolder = this.langService.transform("modalcontainer_4053_ljpdrwwh_TextBox/momCode_f0529325_0urd/placeHolder", this.lang, "");
}