
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { DGMOMGLSYMHJGLRepository } from '../../models/dgmomglsymhjglrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPickingHandler } from '../../viewmodels/handlers/momreservoirareaidmomreservoirareaidmomreservoirareanamelookuppickinghandler';
import { momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChangingHandler } from '../../viewmodels/handlers/momwarehouseidmomwarehouseidmomwarehousenamefieldvaluechanginghandler';
import { DGMOMGLSYMHJGLWHFrmControllerService as DGMOMGLSYMHJGLWHFrmControllerService1 } from '../../services/dgmomglsymhjglwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMHJGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        DGMOMGLSYMHJGLWHFrmControllerService1,
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChangingHandler, multi: true },
        ]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7')
    momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7: LookupGridComponent;
            
    @ViewChild('momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0')
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: BasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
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
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7', this.momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7);
        this.componentManagerService.appendControl('momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0', this.momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0);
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
    momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaName617e77b30nj0LookupPicking = (data) => {
        return this.viewModel.momReservoirAreaIdMomReservoirAreaIdMomReservoirAreaNameLookupPicking.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseIdMomWarehouseIdMomWarehouseName70ef053219j7DialogTitle = this.langService.transform("LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7/dialogTitle", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7_PlaceHolder = this.langService.transform("LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_70ef0532_19j7QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomReservoirAreaIdMomReservoirAreaIdMomReservoirAreaName617e77b30nj0DialogTitle = this.langService.transform("LookupEdit/momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0/dialogTitle", this.lang, "");
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0_PlaceHolder = this.langService.transform("LookupEdit/momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0/placeHolder", this.lang, "");
    momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_617e77b3_0nj0QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momDryingMachineType_f3bf5aed_65zoEnumData = [
        {
            "name": this.langService.transform("EnumField/momDryingMachineType_f3bf5aed_65zo/enumData/0", this.lang, "常规"),
            "value": "0"
        },
        {
            "name": this.langService.transform("EnumField/momDryingMachineType_f3bf5aed_65zo/enumData/1", this.lang, "核电"),
            "value": "1"
        }
    ];
    momDryingMachineType_f3bf5aed_65zo_PlaceHolder = this.langService.transform("EnumField/momDryingMachineType_f3bf5aed_65zo/placeHolder", this.lang, "");
    momDryingMachineNumber_e2a9d320_qfvq_PlaceHolder = this.langService.transform("TextBox/momDryingMachineNumber_e2a9d320_qfvq/placeHolder", this.lang, "");
    momDryingMachineName_ecd0a76e_82r8_PlaceHolder = this.langService.transform("TextBox/momDryingMachineName_ecd0a76e_82r8/placeHolder", this.lang, "");
}